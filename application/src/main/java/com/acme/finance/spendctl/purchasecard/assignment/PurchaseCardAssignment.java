package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;

/** A purchase card assignment as the purchase card team keeps it. */
public final class PurchaseCardAssignment {
    private String code;
    private String title;
    private final int durationMinutes;
    private final int quantity;
    private final String source;
    private int expiresAt;
    private final double floorValue;
    private final int graceDays;
    private final int batchSize;
    private final double exposure;
    private PurchaseCardAssignmentStatus status;

    public PurchaseCardAssignment(
            String code,
            String title,
            int durationMinutes,
            int quantity,
            String source,
            int expiresAt,
            double floorValue,
            int graceDays,
            int batchSize,
            double exposure,
            PurchaseCardAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.quantity = quantity;
        this.source = source;
        this.expiresAt = expiresAt;
        this.floorValue = floorValue;
        this.graceDays = graceDays;
        this.batchSize = batchSize;
        this.exposure = exposure;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getExposure() {
        return exposure;
    }

    public PurchaseCardAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardAssignmentStatus status) {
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

    public boolean canMoveTo(PurchaseCardAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PurchaseCardAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) graceDays - (double) batchSize) * 100.0) / 100.0;
    }

    public PurchaseCardAssignment copy() {
        return new PurchaseCardAssignment(
                code,
                title,
                durationMinutes,
                quantity,
                source,
                expiresAt,
                floorValue,
                graceDays,
                batchSize,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
