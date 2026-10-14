package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a primary schedule preference and its current status. */
public final class PrimarySchedulePreference {
    private String code;
    private String title;
    private int createdAt;
    private final int startsAt;
    private final double amount;
    private final boolean visible;
    private String phone;
    private final String invoiceRef;
    private final String name;
    private final String country;
    private PrimarySchedulePreferenceStatus status;

    public PrimarySchedulePreference(
            String code,
            String title,
            int createdAt,
            int startsAt,
            double amount,
            boolean visible,
            String phone,
            String invoiceRef,
            String name,
            String country,
            PrimarySchedulePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.startsAt = startsAt;
        this.amount = amount;
        this.visible = visible;
        this.phone = phone;
        this.invoiceRef = invoiceRef;
        this.name = name;
        this.country = country;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public PrimarySchedulePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySchedulePreferenceStatus status) {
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

    public boolean canMoveTo(PrimarySchedulePreferenceStatus next) {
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
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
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
                return next == PrimarySchedulePreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PrimarySchedulePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary schedule preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary schedule preference", code);
    }

    public double netTotal() {
        return Math.round(((double) createdAt + amount) * 100.0) / 100.0;
    }

    public PrimarySchedulePreference copy() {
        return new PrimarySchedulePreference(
                code,
                title,
                createdAt,
                startsAt,
                amount,
                visible,
                phone,
                invoiceRef,
                name,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
