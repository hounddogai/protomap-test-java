package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;

/** A reconciliation manifest as the reconciliation team keeps it. */
public final class ReconciliationManifest {
    private String code;
    private final String title;
    private final String description;
    private double cost;
    private int bookingDate;
    private String counterparty;
    private ReconciliationManifestStatus status;

    public ReconciliationManifest(
            String code,
            String title,
            String description,
            double cost,
            int bookingDate,
            String counterparty,
            ReconciliationManifestStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.counterparty = counterparty;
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

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public ReconciliationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationManifestStatus status) {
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

    public boolean canMoveTo(ReconciliationManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ReconciliationManifestStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ReconciliationManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round((cost + (double) bookingDate) * 100.0) / 100.0;
    }

    public ReconciliationManifest copy() {
        return new ReconciliationManifest(code, title, description, cost, bookingDate, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
