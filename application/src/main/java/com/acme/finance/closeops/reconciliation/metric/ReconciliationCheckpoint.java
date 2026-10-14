package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;

/** A reconciliation checkpoint. Its code is unique within a tenant. */
public final class ReconciliationCheckpoint {
    private final String code;
    private String name;
    private final String costCenter;
    private String label;
    private final boolean visible;
    private final double score;
    private final String country;
    private final double minimum;
    private final String checksum;
    private final double cost;
    private final String region;
    private ReconciliationCheckpointStatus status;

    public ReconciliationCheckpoint(
            String code,
            String name,
            String costCenter,
            String label,
            boolean visible,
            double score,
            String country,
            double minimum,
            String checksum,
            double cost,
            String region,
            ReconciliationCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.label = label;
        this.visible = visible;
        this.score = score;
        this.country = country;
        this.minimum = minimum;
        this.checksum = checksum;
        this.cost = cost;
        this.region = region;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public String getCountry() {
        return country;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCost() {
        return cost;
    }

    public String getRegion() {
        return region;
    }

    public ReconciliationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationCheckpointStatus status) {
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

    public boolean canMoveTo(ReconciliationCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReconciliationCheckpointStatus.DONE;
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

    public void moveTo(ReconciliationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "reconciliation checkpoint", code);
    }

    public double netTotal() {
        return Math.round((cost + minimum) * 100.0) / 100.0;
    }

    public ReconciliationCheckpoint copy() {
        return new ReconciliationCheckpoint(
                code,
                name,
                costCenter,
                label,
                visible,
                score,
                country,
                minimum,
                checksum,
                cost,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
