package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;

/** A scheduled nav quota as the nav team keeps it. */
public final class ScheduledNavQuota {
    private String code;
    private final String name;
    private final String country;
    private String invoiceRef;
    private final String notes;
    private int attempts;
    private final double amount;
    private int windowDays;
    private ScheduledNavQuotaStatus status;

    public ScheduledNavQuota(
            String code,
            String name,
            String country,
            String invoiceRef,
            String notes,
            int attempts,
            double amount,
            int windowDays,
            ScheduledNavQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.invoiceRef = invoiceRef;
        this.notes = notes;
        this.attempts = attempts;
        this.amount = amount;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getAmount() {
        return amount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public ScheduledNavQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledNavQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledNavQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledNavQuotaStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ScheduledNavQuotaStatus.COMPLETED || next == ScheduledNavQuotaStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledNavQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledNavQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled nav quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedVolume() {
        return Math.round((double) attempts * (double) windowDays * 100.0) / 100.0;
    }

    public ScheduledNavQuota copy() {
        return new ScheduledNavQuota(code, name, country, invoiceRef, notes, attempts, amount, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
