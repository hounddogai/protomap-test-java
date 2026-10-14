package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;

/** A collateral request. Its code is unique within a tenant. */
public final class CollateralRequest {
    private final String code;
    private final String name;
    private final String externalRef;
    private String counterparty;
    private final String costCenter;
    private double budget;
    private final double score;
    private final String entityCode;
    private final int durationMinutes;
    private final int sequence;
    private int revision;
    private CollateralRequestStatus status;

    public CollateralRequest(
            String code,
            String name,
            String externalRef,
            String counterparty,
            String costCenter,
            double budget,
            double score,
            String entityCode,
            int durationMinutes,
            int sequence,
            int revision,
            CollateralRequestStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.counterparty = counterparty;
        this.costCenter = costCenter;
        this.budget = budget;
        this.score = score;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.sequence = sequence;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getScore() {
        return score;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getSequence() {
        return sequence;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public CollateralRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralRequestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CollateralRequestStatus.WARMING || next == CollateralRequestStatus.DRAINING;
            }
            case WARMING -> {
                return next == CollateralRequestStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CollateralRequestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CollateralRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) sequence - budget) * 100.0) / 100.0;
    }

    public CollateralRequest copy() {
        return new CollateralRequest(
                code,
                name,
                externalRef,
                counterparty,
                costCenter,
                budget,
                score,
                entityCode,
                durationMinutes,
                sequence,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
