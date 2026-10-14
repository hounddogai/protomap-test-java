package com.acme.finance.fpna.headcountplan.planledger;

/** How screens and exports show a headcount plan policy. */
public record HeadcountPlanPolicyView(
        String codeText,
        String titleText,
        String checksumText,
        String exposureText,
        String activeText,
        String weight,
        String floorValue,
        String statusLabel) {}
