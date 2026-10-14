package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.text.Text;

/** A plan version threshold. Its code is unique within a tenant. */
public final class PlanVersionThreshold {
    private final String code;
    private final String name;
    private final String counterparty;
    private final int batchSize;
    private final String locale;
    private final double score;
    private final double rate;
    private PlanVersionThresholdStatus status;

    public PlanVersionThreshold(
            String code,
            String name,
            String counterparty,
            int batchSize,
            String locale,
            double score,
            double rate,
            PlanVersionThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.batchSize = batchSize;
        this.locale = locale;
        this.score = score;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLocale() {
        return locale;
    }

    public double getScore() {
        return score;
    }

    public double getRate() {
        return rate;
    }

    public PlanVersionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionThresholdStatus status) {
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

    public boolean canMoveTo(PlanVersionThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round(((double) batchSize - rate) * 100.0) / 100.0;
    }

    public PlanVersionThreshold copy() {
        return new PlanVersionThreshold(code, name, counterparty, batchSize, locale, score, rate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
