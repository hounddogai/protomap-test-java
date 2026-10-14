package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;

/** A lenient filing rule as the filing team keeps it. */
public final class LenientFilingRule {
    private String code;
    private final String title;
    private final double principal;
    private String notes;
    private final String region;
    private final String contactEmail;
    private final double discount;
    private double rate;
    private final String ledgerCode;
    private LenientFilingRuleStatus status;

    public LenientFilingRule(
            String code,
            String title,
            double principal,
            String notes,
            String region,
            String contactEmail,
            double discount,
            double rate,
            String ledgerCode,
            LenientFilingRuleStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.notes = notes;
        this.region = region;
        this.contactEmail = contactEmail;
        this.discount = discount;
        this.rate = rate;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getRegion() {
        return region;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getDiscount() {
        return discount;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public LenientFilingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientFilingRuleStatus status) {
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

    public boolean canMoveTo(LenientFilingRuleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientFilingRuleStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == LenientFilingRuleStatus.RESOLVED || next == LenientFilingRuleStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientFilingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient filing rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient filing rule", code);
    }

    public double effectiveValue() {
        return Math.round((discount - rate) * 100.0) / 100.0;
    }

    public LenientFilingRule copy() {
        return new LenientFilingRule(
                code,
                title,
                principal,
                notes,
                region,
                contactEmail,
                discount,
                rate,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
