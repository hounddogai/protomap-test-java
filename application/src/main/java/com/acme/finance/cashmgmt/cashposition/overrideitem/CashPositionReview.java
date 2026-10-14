package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.text.Text;

/** One cash position review, with what the planners need to act on it. */
public final class CashPositionReview {
    private final String code;
    private String title;
    private String channel;
    private final double ratio;
    private double cost;
    private final int graceDays;
    private double weight;
    private final double floorValue;
    private final boolean visible;
    private final String checksum;
    private final boolean archived;
    private CashPositionReviewStatus status;

    public CashPositionReview(
            String code,
            String title,
            String channel,
            double ratio,
            double cost,
            int graceDays,
            double weight,
            double floorValue,
            boolean visible,
            String checksum,
            boolean archived,
            CashPositionReviewStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.ratio = ratio;
        this.cost = cost;
        this.graceDays = graceDays;
        this.weight = weight;
        this.floorValue = floorValue;
        this.visible = visible;
        this.checksum = checksum;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isArchived() {
        return archived;
    }

    public CashPositionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionReviewStatus status) {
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

    public boolean canMoveTo(CashPositionReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CashPositionReviewStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CashPositionReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(floorValue * (double) graceDays * 100.0) / 100.0;
    }

    public CashPositionReview copy() {
        return new CashPositionReview(
                code,
                title,
                channel,
                ratio,
                cost,
                graceDays,
                weight,
                floorValue,
                visible,
                checksum,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
