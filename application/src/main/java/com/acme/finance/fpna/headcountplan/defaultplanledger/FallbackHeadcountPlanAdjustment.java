package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.text.Text;

/** A fallback headcount plan adjustment as the headcount plan team keeps it. */
public final class FallbackHeadcountPlanAdjustment {
    private String code;
    private final String name;
    private String source;
    private double discount;
    private final double principal;
    private final double score;
    private final boolean archived;
    private String category;
    private final double floorValue;
    private FallbackHeadcountPlanAdjustmentStatus status;

    public FallbackHeadcountPlanAdjustment(
            String code,
            String name,
            String source,
            double discount,
            double principal,
            double score,
            boolean archived,
            String category,
            double floorValue,
            FallbackHeadcountPlanAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.discount = discount;
        this.principal = principal;
        this.score = score;
        this.archived = archived;
        this.category = category;
        this.floorValue = floorValue;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public FallbackHeadcountPlanAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanAdjustmentStatus status) {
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

    public boolean canMoveTo(FallbackHeadcountPlanAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FallbackHeadcountPlanAdjustmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackHeadcountPlanAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round(floorValue * score * 100.0) / 100.0;
    }

    public FallbackHeadcountPlanAdjustment copy() {
        return new FallbackHeadcountPlanAdjustment(
                code,
                name,
                source,
                discount,
                principal,
                score,
                archived,
                category,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
