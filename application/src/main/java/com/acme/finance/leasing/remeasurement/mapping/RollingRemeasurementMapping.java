package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;

/** A rolling remeasurement mapping as the remeasurement team keeps it. */
public final class RollingRemeasurementMapping {
    private String code;
    private String name;
    private final double score;
    private int createdAt;
    private double taxRate;
    private String checksum;
    private int sequence;
    private RollingRemeasurementMappingStatus status;

    public RollingRemeasurementMapping(
            String code,
            String name,
            double score,
            int createdAt,
            double taxRate,
            String checksum,
            int sequence,
            RollingRemeasurementMappingStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
        this.checksum = checksum;
        this.sequence = sequence;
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

    public double getScore() {
        return score;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public RollingRemeasurementMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRemeasurementMappingStatus status) {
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

    public boolean canMoveTo(RollingRemeasurementMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingRemeasurementMappingStatus.GRANTED || next == RollingRemeasurementMappingStatus.REVOKED;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingRemeasurementMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling remeasurement mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round((score - taxRate) * 100.0) / 100.0;
    }

    public RollingRemeasurementMapping copy() {
        return new RollingRemeasurementMapping(code, name, score, createdAt, taxRate, checksum, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
