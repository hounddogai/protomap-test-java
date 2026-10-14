package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation profile and its current status. */
public final class ConsolidationProfile {
    private String code;
    private final String label;
    private final double approvalLimit;
    private String country;
    private String glAccount;
    private final String invoiceRef;
    private final String channel;
    private double maximum;
    private final double rate;
    private final boolean approved;
    private final String checksum;
    private ConsolidationProfileStatus status;

    public ConsolidationProfile(
            String code,
            String label,
            double approvalLimit,
            String country,
            String glAccount,
            String invoiceRef,
            String channel,
            double maximum,
            double rate,
            boolean approved,
            String checksum,
            ConsolidationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.country = country;
        this.glAccount = glAccount;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.maximum = maximum;
        this.rate = rate;
        this.approved = approved;
        this.checksum = checksum;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getRate() {
        return rate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChecksum() {
        return checksum;
    }

    public ConsolidationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ConsolidationProfileStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ConsolidationProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation profile", code);
    }

    public double projectedExposure() {
        return Math.round(maximum * approvalLimit * 100.0) / 100.0;
    }

    public ConsolidationProfile copy() {
        return new ConsolidationProfile(
                code,
                label,
                approvalLimit,
                country,
                glAccount,
                invoiceRef,
                channel,
                maximum,
                rate,
                approved,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
