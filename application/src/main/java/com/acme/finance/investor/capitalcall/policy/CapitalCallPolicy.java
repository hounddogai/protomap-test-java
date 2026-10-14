package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;

/** A capital call policy as the capital call team keeps it. */
public final class CapitalCallPolicy {
    private final String code;
    private final String label;
    private final String segment;
    private final double threshold;
    private final String costCenter;
    private int createdAt;
    private final int bookingDate;
    private final String source;
    private final double ratio;
    private final String glAccount;
    private final String contactEmail;
    private CapitalCallPolicyStatus status;

    public CapitalCallPolicy(
            String code,
            String label,
            String segment,
            double threshold,
            String costCenter,
            int createdAt,
            int bookingDate,
            String source,
            double ratio,
            String glAccount,
            String contactEmail,
            CapitalCallPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.threshold = threshold;
        this.costCenter = costCenter;
        this.createdAt = createdAt;
        this.bookingDate = bookingDate;
        this.source = source;
        this.ratio = ratio;
        this.glAccount = glAccount;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSource() {
        return source;
    }

    public double getRatio() {
        return ratio;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public CapitalCallPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallPolicyStatus status) {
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

    public boolean canMoveTo(CapitalCallPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CapitalCallPolicyStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == CapitalCallPolicyStatus.REOPENED || next == CapitalCallPolicyStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CapitalCallPolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round((ratio + (double) createdAt) * 100.0) / 100.0;
    }

    public CapitalCallPolicy copy() {
        return new CapitalCallPolicy(
                code,
                label,
                segment,
                threshold,
                costCenter,
                createdAt,
                bookingDate,
                source,
                ratio,
                glAccount,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
