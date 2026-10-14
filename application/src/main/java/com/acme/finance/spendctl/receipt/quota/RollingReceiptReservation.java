package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a rolling receipt reservation and its current status. */
public final class RollingReceiptReservation {
    private final String code;
    private String title;
    private final String contactEmail;
    private double amount;
    private final Map<String, String> attributes;
    private final boolean pinned;
    private RollingReceiptReservationStatus status;

    public RollingReceiptReservation(
            String code,
            String title,
            String contactEmail,
            double amount,
            Map<String, String> attributes,
            boolean pinned,
            RollingReceiptReservationStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.amount = amount;
        this.attributes = attributes;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public RollingReceiptReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RollingReceiptReservationStatus status) {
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

    public boolean canMoveTo(RollingReceiptReservationStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingReceiptReservationStatus.QUEUED;
            }
            case QUEUED -> {
                return next == RollingReceiptReservationStatus.RUNNING || next == RollingReceiptReservationStatus.DONE;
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
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingReceiptReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling receipt reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return amount;
    }

    public RollingReceiptReservation copy() {
        return new RollingReceiptReservation(code, title, contactEmail, amount, attributes, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
