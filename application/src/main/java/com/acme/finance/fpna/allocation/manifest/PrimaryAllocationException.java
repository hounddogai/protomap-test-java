package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a primary allocation exception and its current status. */
public final class PrimaryAllocationException {
    private final String code;
    private String name;
    private String entityCode;
    private final double score;
    private final double amount;
    private final int durationMinutes;
    private String source;
    private int createdAt;
    private final int limit;
    private PrimaryAllocationExceptionStatus status;

    public PrimaryAllocationException(
            String code,
            String name,
            String entityCode,
            double score,
            double amount,
            int durationMinutes,
            String source,
            int createdAt,
            int limit,
            PrimaryAllocationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.score = score;
        this.amount = amount;
        this.durationMinutes = durationMinutes;
        this.source = source;
        this.createdAt = createdAt;
        this.limit = limit;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getScore() {
        return score;
    }

    public double getAmount() {
        return amount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getLimit() {
        return limit;
    }

    public PrimaryAllocationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAllocationExceptionStatus status) {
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

    public boolean canMoveTo(PrimaryAllocationExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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
                return next == PrimaryAllocationExceptionStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAllocationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary allocation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round((double) limit * amount * 100.0) / 100.0;
    }

    public PrimaryAllocationException copy() {
        return new PrimaryAllocationException(
                code,
                name,
                entityCode,
                score,
                amount,
                durationMinutes,
                source,
                createdAt,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
