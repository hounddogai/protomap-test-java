package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;

/** One batched variance profile, with what the planners need to act on it. */
public final class BatchedVarianceProfile {
    private final String code;
    private final String title;
    private final String phone;
    private final String ownerId;
    private final int capacity;
    private final double threshold;
    private final String fiscalPeriod;
    private int expiresAt;
    private final String region;
    private BatchedVarianceProfileStatus status;

    public BatchedVarianceProfile(
            String code,
            String title,
            String phone,
            String ownerId,
            int capacity,
            double threshold,
            String fiscalPeriod,
            int expiresAt,
            String region,
            BatchedVarianceProfileStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.ownerId = ownerId;
        this.capacity = capacity;
        this.threshold = threshold;
        this.fiscalPeriod = fiscalPeriod;
        this.expiresAt = expiresAt;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRegion() {
        return region;
    }

    public BatchedVarianceProfileStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedVarianceProfileStatus status) {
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

    public boolean canMoveTo(BatchedVarianceProfileStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedVarianceProfileStatus.VALIDATED || next == BatchedVarianceProfileStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedVarianceProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched variance profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netVolume() {
        return Math.round(((double) expiresAt - threshold) * 100.0) / 100.0;
    }

    public BatchedVarianceProfile copy() {
        return new BatchedVarianceProfile(
                code,
                title,
                phone,
                ownerId,
                capacity,
                threshold,
                fiscalPeriod,
                expiresAt,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
