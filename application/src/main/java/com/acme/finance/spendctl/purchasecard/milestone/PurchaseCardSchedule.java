package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;

/** One purchase card schedule, with what the planners need to act on it. */
public final class PurchaseCardSchedule {
    private final String code;
    private final String title;
    private String region;
    private String ownerId;
    private final String unit;
    private final boolean pinned;
    private final double score;
    private PurchaseCardScheduleStatus status;

    public PurchaseCardSchedule(
            String code,
            String title,
            String region,
            String ownerId,
            String unit,
            boolean pinned,
            double score,
            PurchaseCardScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.ownerId = ownerId;
        this.unit = unit;
        this.pinned = pinned;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getScore() {
        return score;
    }

    public PurchaseCardScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardScheduleStatus status) {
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

    public boolean canMoveTo(PurchaseCardScheduleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PurchaseCardScheduleStatus.PUBLISHED || next == PurchaseCardScheduleStatus.RETIRED;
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
                return next == PurchaseCardScheduleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public PurchaseCardSchedule copy() {
        return new PurchaseCardSchedule(code, title, region, ownerId, unit, pinned, score, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
