package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;

/** The record of a tiered plan version threshold and its current status. */
public final class TieredPlanVersionThreshold {
    private String code;
    private String title;
    private final int batchSize;
    private final double minimum;
    private final boolean approved;
    private String phone;
    private final String description;
    private final String checksum;
    private TieredPlanVersionThresholdStatus status;

    public TieredPlanVersionThreshold(
            String code,
            String title,
            int batchSize,
            double minimum,
            boolean approved,
            String phone,
            String description,
            String checksum,
            TieredPlanVersionThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.minimum = minimum;
        this.approved = approved;
        this.phone = phone;
        this.description = description;
        this.checksum = checksum;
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

    public int getBatchSize() {
        return batchSize;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDescription() {
        return description;
    }

    public String getChecksum() {
        return checksum;
    }

    public TieredPlanVersionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPlanVersionThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredPlanVersionThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredPlanVersionThresholdStatus.REJECTED;
            }
            case APPROVED -> {
                return next == TieredPlanVersionThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == TieredPlanVersionThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TieredPlanVersionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered plan version threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered plan version threshold", code);
    }

    public double projectedValue() {
        return Math.round(minimum * (double) batchSize * 100.0) / 100.0;
    }

    public TieredPlanVersionThreshold copy() {
        return new TieredPlanVersionThreshold(
                code,
                title,
                batchSize,
                minimum,
                approved,
                phone,
                description,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
