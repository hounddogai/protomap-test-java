package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;

/** The record of a accrual checkpoint and its current status. */
public final class AccrualCheckpoint {
    private String code;
    private String name;
    private int revision;
    private final double ratio;
    private String country;
    private AccrualCheckpointStatus status;

    public AccrualCheckpoint(
            String code,
            String name,
            int revision,
            double ratio,
            String country,
            AccrualCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.ratio = ratio;
        this.country = country;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public AccrualCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AccrualCheckpointStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == AccrualCheckpointStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AccrualCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round(ratio * (double) revision * 100.0) / 100.0;
    }

    public AccrualCheckpoint copy() {
        return new AccrualCheckpoint(code, name, revision, ratio, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
