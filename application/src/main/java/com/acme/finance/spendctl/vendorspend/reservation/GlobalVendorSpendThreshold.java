package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a global vendor spend threshold and its current status. */
public final class GlobalVendorSpendThreshold {
    private String code;
    private String label;
    private final double approvalLimit;
    private final double principal;
    private String segment;
    private final int durationMinutes;
    private String glAccount;
    private final int sequence;
    private final String source;
    private final String title;
    private GlobalVendorSpendThresholdStatus status;

    public GlobalVendorSpendThreshold(
            String code,
            String label,
            double approvalLimit,
            double principal,
            String segment,
            int durationMinutes,
            String glAccount,
            int sequence,
            String source,
            String title,
            GlobalVendorSpendThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.principal = principal;
        this.segment = segment;
        this.durationMinutes = durationMinutes;
        this.glAccount = glAccount;
        this.sequence = sequence;
        this.source = source;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getSequence() {
        return sequence;
    }

    public String getSource() {
        return source;
    }

    public String getTitle() {
        return title;
    }

    public GlobalVendorSpendThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalVendorSpendThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalVendorSpendThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalVendorSpendThresholdStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == GlobalVendorSpendThresholdStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalVendorSpendThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global vendor spend threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) durationMinutes + (double) sequence) * 100.0) / 100.0;
    }

    public GlobalVendorSpendThreshold copy() {
        return new GlobalVendorSpendThreshold(
                code,
                label,
                approvalLimit,
                principal,
                segment,
                durationMinutes,
                glAccount,
                sequence,
                source,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
