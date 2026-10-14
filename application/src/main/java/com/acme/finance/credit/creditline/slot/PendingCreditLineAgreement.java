package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.text.Text;

/** A pending credit line agreement. Its code is unique within a tenant. */
public final class PendingCreditLineAgreement {
    private final String code;
    private final String title;
    private final int priority;
    private final int batchSize;
    private final double score;
    private final String source;
    private final double floorValue;
    private int createdAt;
    private final double weight;
    private final int capacity;
    private final String fiscalPeriod;
    private PendingCreditLineAgreementStatus status;

    public PendingCreditLineAgreement(
            String code,
            String title,
            int priority,
            int batchSize,
            double score,
            String source,
            double floorValue,
            int createdAt,
            double weight,
            int capacity,
            String fiscalPeriod,
            PendingCreditLineAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.batchSize = batchSize;
        this.score = score;
        this.source = source;
        this.floorValue = floorValue;
        this.createdAt = createdAt;
        this.weight = weight;
        this.capacity = capacity;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getScore() {
        return score;
    }

    public String getSource() {
        return source;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getWeight() {
        return weight;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public PendingCreditLineAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCreditLineAgreementStatus status) {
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

    public boolean canMoveTo(PendingCreditLineAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PendingCreditLineAgreementStatus.ACTIVE || next == PendingCreditLineAgreementStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PendingCreditLineAgreementStatus.SUSPENDED || next == PendingCreditLineAgreementStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PendingCreditLineAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingCreditLineAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending credit line agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending credit line agreement", code);
    }

    public double weightedVolume() {
        return Math.round((weight + score) * 100.0) / 100.0;
    }

    public PendingCreditLineAgreement copy() {
        return new PendingCreditLineAgreement(
                code,
                title,
                priority,
                batchSize,
                score,
                source,
                floorValue,
                createdAt,
                weight,
                capacity,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
