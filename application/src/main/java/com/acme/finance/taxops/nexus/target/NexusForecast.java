package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;

/** A nexus forecast as the nexus team keeps it. */
public final class NexusForecast {
    private final String code;
    private final String name;
    private final int retries;
    private final String phone;
    private final String notes;
    private int revision;
    private final double rate;
    private NexusForecastStatus status;

    public NexusForecast(
            String code,
            String name,
            int retries,
            String phone,
            String notes,
            int revision,
            double rate,
            NexusForecastStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.phone = phone;
        this.notes = notes;
        this.revision = revision;
        this.rate = rate;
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

    public String getPhone() {
        return phone;
    }

    public String getNotes() {
        return notes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRate() {
        return rate;
    }

    public NexusForecastStatus getStatus() {
        return status;
    }

    public void setStatus(NexusForecastStatus status) {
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

    public boolean canMoveTo(NexusForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == NexusForecastStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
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

    public void moveTo(NexusForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) retries - (double) revision) * 100.0) / 100.0;
    }

    public NexusForecast copy() {
        return new NexusForecast(code, name, retries, phone, notes, revision, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
