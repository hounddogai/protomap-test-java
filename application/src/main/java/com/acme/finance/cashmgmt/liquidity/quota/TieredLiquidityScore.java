package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A tiered liquidity score. Its code is unique within a tenant. */
public final class TieredLiquidityScore {
    private String code;
    private final String title;
    private final String fiscalPeriod;
    private final List<String> tags;
    private int durationMinutes;
    private final int capacity;
    private final int batchSize;
    private int createdAt;
    private final double approvalLimit;
    private final double exposure;
    private final int limit;
    private TieredLiquidityScoreStatus status;

    public TieredLiquidityScore(
            String code,
            String title,
            String fiscalPeriod,
            List<String> tags,
            int durationMinutes,
            int capacity,
            int batchSize,
            int createdAt,
            double approvalLimit,
            double exposure,
            int limit,
            TieredLiquidityScoreStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.tags = tags;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.batchSize = batchSize;
        this.createdAt = createdAt;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.limit = limit;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public int getLimit() {
        return limit;
    }

    public TieredLiquidityScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLiquidityScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredLiquidityScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredLiquidityScoreStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == TieredLiquidityScoreStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredLiquidityScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered liquidity score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tiered liquidity score", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round((double) capacity * exposure * 100.0) / 100.0;
    }

    public TieredLiquidityScore copy() {
        return new TieredLiquidityScore(
                code,
                title,
                fiscalPeriod,
                tags,
                durationMinutes,
                capacity,
                batchSize,
                createdAt,
                approvalLimit,
                exposure,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
