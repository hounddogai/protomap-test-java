package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.text.Text;

/** A seasonal liquidity request. Its code is unique within a tenant. */
public final class SeasonalLiquidityRequest {
    private String code;
    private final String title;
    private String description;
    private int updatedAt;
    private final double threshold;
    private final double approvalLimit;
    private final int expiresAt;
    private final String category;
    private final String externalRef;
    private final double discount;
    private final String summary;
    private SeasonalLiquidityRequestStatus status;

    public SeasonalLiquidityRequest(
            String code,
            String title,
            String description,
            int updatedAt,
            double threshold,
            double approvalLimit,
            int expiresAt,
            String category,
            String externalRef,
            double discount,
            String summary,
            SeasonalLiquidityRequestStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.updatedAt = updatedAt;
        this.threshold = threshold;
        this.approvalLimit = approvalLimit;
        this.expiresAt = expiresAt;
        this.category = category;
        this.externalRef = externalRef;
        this.discount = discount;
        this.summary = summary;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSummary() {
        return summary;
    }

    public SeasonalLiquidityRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLiquidityRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalLiquidityRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == SeasonalLiquidityRequestStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLiquidityRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal liquidity request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal liquidity request", code);
    }

    public double netValue() {
        return Math.round(approvalLimit * (double) updatedAt * 100.0) / 100.0;
    }

    public SeasonalLiquidityRequest copy() {
        return new SeasonalLiquidityRequest(
                code,
                title,
                description,
                updatedAt,
                threshold,
                approvalLimit,
                expiresAt,
                category,
                externalRef,
                discount,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
