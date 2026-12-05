package com.example.ccnatest;

public class CardDatabase {

    public static final String[][] FLASHCARDS = {
            // OSI és Hálózati Alapok
            {"Melyik az OSI modell 3. rétege?", "Hálózati réteg (Network layer) - Itt történik az IP címzés és az útválasztás (routerek)."},
            {"Melyik az OSI modell 2. rétege?", "Adatkapcsolati réteg (Data Link layer) - Itt dolgoznak a MAC címek és a switchek."},
            {"Mi a különbség a TCP és az UDP között?", "A TCP megbízható, nyugtázott kapcsolatot épít ki. Az UDP gyors, de nem garantálja a csomagok megérkezését."},
            {"Melyik portot használja a SSH és a Telnet?", "SSH: TCP 22 (titkosított), Telnet: TCP 23 (titkosítatlan)."},
            {"Mi az ARP protokoll feladata?", "Address Resolution Protocol: Egy ismert IP-címhez megkeresi a hozzá tartozó fizikai MAC-címet."},

            // Switching és VLAN
            {"Mi a különbség az Access és a Trunk port között?", "Az Access port egyetlen VLAN forgalmát továbbítja, a Trunk port több VLAN forgalmát viszi át 802.1Q címkézéssel."},
            {"Mi a DTP (Dynamic Trunking Protocol) szerepe?", "Automatikusan tárgyalja le a switch portok között, hogy trunk vagy access módba álljanak."},
            {"Melyik CLI parancs mutatja meg a switchen lévő VLAN-okat?", "show vlan brief"},
            {"Mi az STP (Spanning Tree Protocol) célja?", "Megakadályozza a hálózati hurkok (Layer 2 loops) kialakulását a redundáns switch kapcsolatok letiltásával."},
            {"Milyen MAC címet használ a broadcast forgalom?", "FF:FF:FF:FF:FF:FF"},

            // IP Címzés és Subnetting
            {"Hány bites egy IPv4 és egy IPv6 cím?", "Az IPv4 cím 32 bites, az IPv6 cím pedig 128 bites."},
            {"Mi a 127.0.0.1 IP cím szerepe?", "Ez a loopback (visszacsatolási) cím, az eszköz saját hálózati kártyájának tesztelésére szolgál."},
            {"Melyik alhálózati maszk tartozik a /24-es prefixhez?", "255.255.255.0"},
            {"Mi a default gateway (alapértelmezett átjáró)?", "Az a router interfész, amelyen keresztül az eszköz eléri a saját helyi hálózatán kívüli hálózatokat."},

            // Routing és OSPF
            {"Mi a különbség a statikus és a dinamikus routing között?", "A statikus útvonalakat a rendszergazda kézzel írja be, a dinamikus (pl. OSPF) protokollok automatikusan tanulják a hálózatot."},
            {"Mi az OSPF adminisztratív távolsága (AD)?", "110"},
            {"Melyik parancs mutatja meg a router útválasztási tábláját?", "show ip route"},

            // Cisco CLI Parancsok
            {"Hogyan lépsz be Privileged EXEC módba?", "enable"},
            {"Hogyan lépsz be globális konfigurációs módba?", "configure terminal (vagy conf t)"},
            {"Hogyan mentesz el egy Cisco konfigurációt a memóriába?", "copy running-config startup-config (vagy write memory)"},
            {"Melyik parancs kapcsol fel (aktivál) egy router interfészt?", "no shutdown"},
            {"Melyik parancs mutatja meg a router interfészeinek rövid állapotát?", "show ip interface brief"},

            // Biztonság és ACL
            {"Mi a különbség a Standard és az Extended ACL között?", "A Standard (1-99) csak a forrás IP-t nézi. Az Extended (100-199) a forrást, a célt és a portokat is vizsgálja."},
            {"Mi a DHCP Snooping feladata?", "Megakadályozza, hogy a hálózatban illetéktelen (rogue) DHCP szerverek osszanak ki IP címeket."}
    };
}