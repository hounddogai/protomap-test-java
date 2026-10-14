package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement preference and its current status. */
public final class RemeasurementPreference {
    private String code;
    private String title;
    private String ledgerCode;
    private final double score;
    private final String reviewer;
    private double cost;
    private int version;
    private final String checksum;
    private final double minimum;
    private RemeasurementPreferenceStatus status;

    public RemeasurementPreference(
            String code,
            String title,
            String ledgerCode,
            double score,
            String reviewer,
            double cost,
            int version,
            String checksum,
            double minimum,
            RemeasurementPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.score = score;
        this.reviewer = reviewer;
        this.cost = cost;
        this.version = version;
        this.checksum = checksum;
        this.minimum = minimum;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getScore() {
        return score;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getMinimum() {
        return minimum;
    }

    public RemeasurementPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementPreferenceStatus status) {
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

    public boolean canMoveTo(RemeasurementPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RemeasurementPreferenceStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round((score + minimum) * 100.0) / 100.0;
    }

    public RemeasurementPreference copy() {
        return new RemeasurementPreference(
                code,
                title,
                ledgerCode,
                score,
                reviewer,
                cost,
                version,
                checksum,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
