package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.text.Text;

/** The record of a tiered covenant claim and its current status. */
public final class TieredCovenantClaim {
    private String code;
    private final String label;
    private double amount;
    private String locale;
    private final double threshold;
    private String contactEmail;
    private final String timezone;
    private final int windowDays;
    private final boolean archived;
    private final String segment;
    private TieredCovenantClaimStatus status;

    public TieredCovenantClaim(
            String code,
            String label,
            double amount,
            String locale,
            double threshold,
            String contactEmail,
            String timezone,
            int windowDays,
            boolean archived,
            String segment,
            TieredCovenantClaimStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.locale = locale;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.timezone = timezone;
        this.windowDays = windowDays;
        this.archived = archived;
        this.segment = segment;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSegment() {
        return segment;
    }

    public TieredCovenantClaimStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCovenantClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredCovenantClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == TieredCovenantClaimStatus.SUSPENDED || next == TieredCovenantClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == TieredCovenantClaimStatus.SUSPENDED || next == TieredCovenantClaimStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredCovenantClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered covenant claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered covenant claim", code);
    }

    public double netLoad() {
        return Math.round(((double) windowDays + threshold) * 100.0) / 100.0;
    }

    public TieredCovenantClaim copy() {
        return new TieredCovenantClaim(
                code,
                label,
                amount,
                locale,
                threshold,
                contactEmail,
                timezone,
                windowDays,
                archived,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
