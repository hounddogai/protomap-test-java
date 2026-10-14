package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.text.Text;

/** A spend limit exception as the spend limit team keeps it. */
public final class SpendLimitException {
    private final String code;
    private final String title;
    private final int quantity;
    private final double ceiling;
    private final double threshold;
    private int version;
    private final double weight;
    private final String costCenter;
    private final double cost;
    private int updatedAt;
    private final String country;
    private SpendLimitExceptionStatus status;

    public SpendLimitException(
            String code,
            String title,
            int quantity,
            double ceiling,
            double threshold,
            int version,
            double weight,
            String costCenter,
            double cost,
            int updatedAt,
            String country,
            SpendLimitExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.threshold = threshold;
        this.version = version;
        this.weight = weight;
        this.costCenter = costCenter;
        this.cost = cost;
        this.updatedAt = updatedAt;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getWeight() {
        return weight;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCost() {
        return cost;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCountry() {
        return country;
    }

    public SpendLimitExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitExceptionStatus status) {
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

    public boolean canMoveTo(SpendLimitExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SpendLimitExceptionStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == SpendLimitExceptionStatus.PUBLISHED || next == SpendLimitExceptionStatus.RETIRED;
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

    public void moveTo(SpendLimitExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((cost - (double) quantity) * 100.0) / 100.0;
    }

    public SpendLimitException copy() {
        return new SpendLimitException(
                code,
                title,
                quantity,
                ceiling,
                threshold,
                version,
                weight,
                costCenter,
                cost,
                updatedAt,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
