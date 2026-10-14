package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;

/** A policy breach group as the policy breach team keeps it. */
public final class PolicyBreachGroup {
    private final String code;
    private final String title;
    private final double interestRate;
    private final String source;
    private final double exposure;
    private final String summary;
    private final int bookingDate;
    private final int retries;
    private int expiresAt;
    private final String label;
    private final String region;
    private PolicyBreachGroupStatus status;

    public PolicyBreachGroup(
            String code,
            String title,
            double interestRate,
            String source,
            double exposure,
            String summary,
            int bookingDate,
            int retries,
            int expiresAt,
            String label,
            String region,
            PolicyBreachGroupStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.source = source;
        this.exposure = exposure;
        this.summary = summary;
        this.bookingDate = bookingDate;
        this.retries = retries;
        this.expiresAt = expiresAt;
        this.label = label;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSource() {
        return source;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSummary() {
        return summary;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRetries() {
        return retries;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public PolicyBreachGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PolicyBreachGroupStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PolicyBreachGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "policy breach group", code);
    }

    public double effectiveLoad() {
        return Math.round(exposure * (double) expiresAt * 100.0) / 100.0;
    }

    public PolicyBreachGroup copy() {
        return new PolicyBreachGroup(
                code,
                title,
                interestRate,
                source,
                exposure,
                summary,
                bookingDate,
                retries,
                expiresAt,
                label,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
