package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a fallback contract record and its current status. */
public final class FallbackContractRecord {
    private final String code;
    private String name;
    private int batchSize;
    private final double margin;
    private final String source;
    private double weight;
    private final int tenorDays;
    private final double threshold;
    private int createdAt;
    private FallbackContractRecordStatus status;

    public FallbackContractRecord(
            String code,
            String name,
            int batchSize,
            double margin,
            String source,
            double weight,
            int tenorDays,
            double threshold,
            int createdAt,
            FallbackContractRecordStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.margin = margin;
        this.source = source;
        this.weight = weight;
        this.tenorDays = tenorDays;
        this.threshold = threshold;
        this.createdAt = createdAt;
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

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public FallbackContractRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackContractRecordStatus status) {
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

    public boolean canMoveTo(FallbackContractRecordStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FallbackContractRecordStatus.DRAINING || next == FallbackContractRecordStatus.STOPPED;
            }
            case WARMING -> {
                return next == FallbackContractRecordStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackContractRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback contract record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fallback contract record", code);
    }

    public double netExposure() {
        return Math.round((double) batchSize * margin * 100.0) / 100.0;
    }

    public FallbackContractRecord copy() {
        return new FallbackContractRecord(
                code,
                name,
                batchSize,
                margin,
                source,
                weight,
                tenorDays,
                threshold,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
