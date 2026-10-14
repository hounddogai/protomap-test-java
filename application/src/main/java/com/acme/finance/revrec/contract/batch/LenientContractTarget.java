package com.acme.finance.revrec.contract.batch;

import com.acme.finance.kit.text.Text;

/** A lenient contract target as the contract team keeps it. */
public final class LenientContractTarget {
    private final String code;
    private String name;
    private String locale;
    private int bookingDate;
    private final boolean archived;
    private final String currency;
    private final String reviewer;
    private final int quantity;
    private final String timezone;
    private final double threshold;
    private final String summary;
    private LenientContractTargetStatus status;

    public LenientContractTarget(
            String code,
            String name,
            String locale,
            int bookingDate,
            boolean archived,
            String currency,
            String reviewer,
            int quantity,
            String timezone,
            double threshold,
            String summary,
            LenientContractTargetStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.currency = currency;
        this.reviewer = reviewer;
        this.quantity = quantity;
        this.timezone = timezone;
        this.threshold = threshold;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getSummary() {
        return summary;
    }

    public LenientContractTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LenientContractTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientContractTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientContractTargetStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LenientContractTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientContractTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient contract target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient contract target", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) quantity + threshold) * 100.0) / 100.0;
    }

    public LenientContractTarget copy() {
        return new LenientContractTarget(
                code,
                name,
                locale,
                bookingDate,
                archived,
                currency,
                reviewer,
                quantity,
                timezone,
                threshold,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
