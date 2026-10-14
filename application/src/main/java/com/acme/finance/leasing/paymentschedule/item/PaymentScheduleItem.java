package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.text.Text;

/** One payment schedule item, with what the planners need to act on it. */
public final class PaymentScheduleItem {
    private final String code;
    private String name;
    private final String costCenter;
    private int version;
    private String category;
    private double score;
    private final double margin;
    private int endsAt;
    private final double taxRate;
    private final int createdAt;
    private PaymentScheduleItemStatus status;

    public PaymentScheduleItem(
            String code,
            String name,
            String costCenter,
            int version,
            String category,
            double score,
            double margin,
            int endsAt,
            double taxRate,
            int createdAt,
            PaymentScheduleItemStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.version = version;
        this.category = category;
        this.score = score;
        this.margin = margin;
        this.endsAt = endsAt;
        this.taxRate = taxRate;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getMargin() {
        return margin;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public PaymentScheduleItemStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleItemStatus status) {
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

    public boolean canMoveTo(PaymentScheduleItemStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PaymentScheduleItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round((taxRate - (double) createdAt) * 100.0) / 100.0;
    }

    public PaymentScheduleItem copy() {
        return new PaymentScheduleItem(
                code,
                name,
                costCenter,
                version,
                category,
                score,
                margin,
                endsAt,
                taxRate,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
