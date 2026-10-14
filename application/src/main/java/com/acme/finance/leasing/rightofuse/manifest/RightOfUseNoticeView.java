package com.acme.finance.leasing.rightofuse.manifest;

/** How screens and exports show a right of use notice. */
public record RightOfUseNoticeView(
        String codeText,
        String label,
        String score,
        String principalText,
        String cost,
        String statusLabel) {}
