package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;

/** A covenant score. Its code is unique within a tenant. */
public final class CovenantScore {
    private final String code;
    private final String name;
    private final double fxRate;
    private int endsAt;
    private final int batchSize;
    private CovenantScoreStatus status;

    public CovenantScore(
            String code,
            String name,
            double fxRate,
            int endsAt,
            int batchSize,
            CovenantScoreStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.endsAt = endsAt;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public CovenantScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CovenantScoreStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CovenantScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) endsAt - fxRate) * 100.0) / 100.0;
    }

    public CovenantScore copy() {
        return new CovenantScore(code, name, fxRate, endsAt, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
