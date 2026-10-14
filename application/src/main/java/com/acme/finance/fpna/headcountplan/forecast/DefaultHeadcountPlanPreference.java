package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;

/** A default headcount plan preference. Its code is unique within a tenant. */
public final class DefaultHeadcountPlanPreference {
    private final String code;
    private final String name;
    private final int retries;
    private final String notes;
    private final String counterparty;
    private final double rate;
    private final String glAccount;
    private final int valueDate;
    private int revision;
    private final int bookingDate;
    private final double weight;
    private DefaultHeadcountPlanPreferenceStatus status;

    public DefaultHeadcountPlanPreference(
            String code,
            String name,
            int retries,
            String notes,
            String counterparty,
            double rate,
            String glAccount,
            int valueDate,
            int revision,
            int bookingDate,
            double weight,
            DefaultHeadcountPlanPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.notes = notes;
        this.counterparty = counterparty;
        this.rate = rate;
        this.glAccount = glAccount;
        this.valueDate = valueDate;
        this.revision = revision;
        this.bookingDate = bookingDate;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public String getNotes() {
        return notes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getRate() {
        return rate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getWeight() {
        return weight;
    }

    public DefaultHeadcountPlanPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultHeadcountPlanPreferenceStatus status) {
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

    public boolean canMoveTo(DefaultHeadcountPlanPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == DefaultHeadcountPlanPreferenceStatus.DONE;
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

    public void moveTo(DefaultHeadcountPlanPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default headcount plan preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "default headcount plan preference", code);
    }

    public double projectedVolume() {
        return Math.round((double) retries * (double) revision * 100.0) / 100.0;
    }

    public DefaultHeadcountPlanPreference copy() {
        return new DefaultHeadcountPlanPreference(
                code,
                name,
                retries,
                notes,
                counterparty,
                rate,
                glAccount,
                valueDate,
                revision,
                bookingDate,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
