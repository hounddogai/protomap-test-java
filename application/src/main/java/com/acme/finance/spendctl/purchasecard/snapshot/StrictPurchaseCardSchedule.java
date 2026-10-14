package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;

/** A strict purchase card schedule. Its code is unique within a tenant. */
public final class StrictPurchaseCardSchedule {
    private String code;
    private final String title;
    private final boolean active;
    private double weight;
    private String checksum;
    private final String label;
    private final double ceiling;
    private final String channel;
    private final String costCenter;
    private StrictPurchaseCardScheduleStatus status;

    public StrictPurchaseCardSchedule(
            String code,
            String title,
            boolean active,
            double weight,
            String checksum,
            String label,
            double ceiling,
            String channel,
            String costCenter,
            StrictPurchaseCardScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.weight = weight;
        this.checksum = checksum;
        this.label = label;
        this.ceiling = ceiling;
        this.channel = channel;
        this.costCenter = costCenter;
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

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getChannel() {
        return channel;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public StrictPurchaseCardScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPurchaseCardScheduleStatus status) {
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

    public boolean canMoveTo(StrictPurchaseCardScheduleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == StrictPurchaseCardScheduleStatus.RUNNING || next == StrictPurchaseCardScheduleStatus.FAILED;
            }
            case RUNNING -> {
                return next == StrictPurchaseCardScheduleStatus.DONE || next == StrictPurchaseCardScheduleStatus.FAILED;
            }
            case DONE -> {
                return next == StrictPurchaseCardScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictPurchaseCardScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict purchase card schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(ceiling * weight * 100.0) / 100.0;
    }

    public StrictPurchaseCardSchedule copy() {
        return new StrictPurchaseCardSchedule(
                code,
                title,
                active,
                weight,
                checksum,
                label,
                ceiling,
                channel,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
