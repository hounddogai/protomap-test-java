package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.text.Text;

/** The record of a global pool tier and its current status. */
public final class GlobalPoolTier {
    private final String code;
    private String label;
    private final int durationMinutes;
    private final String title;
    private String counterparty;
    private final int bookingDate;
    private final String contactEmail;
    private final String ownerId;
    private final boolean pinned;
    private GlobalPoolTierStatus status;

    public GlobalPoolTier(
            String code,
            String label,
            int durationMinutes,
            String title,
            String counterparty,
            int bookingDate,
            String contactEmail,
            String ownerId,
            boolean pinned,
            GlobalPoolTierStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.title = title;
        this.counterparty = counterparty;
        this.bookingDate = bookingDate;
        this.contactEmail = contactEmail;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public GlobalPoolTierStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPoolTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalPoolTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalPoolTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global pool tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global pool tier", code);
    }

    public double netLoad() {
        return Math.round(((double) durationMinutes - (double) bookingDate) * 100.0) / 100.0;
    }

    public GlobalPoolTier copy() {
        return new GlobalPoolTier(
                code,
                label,
                durationMinutes,
                title,
                counterparty,
                bookingDate,
                contactEmail,
                ownerId,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
