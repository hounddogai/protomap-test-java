package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;

/** One variance adjustment, with what the planners need to act on it. */
public final class VarianceAdjustment {
    private String code;
    private String title;
    private final double discount;
    private double weight;
    private final double amount;
    private final String contactEmail;
    private String country;
    private int updatedAt;
    private VarianceAdjustmentStatus status;

    public VarianceAdjustment(
            String code,
            String title,
            double discount,
            double weight,
            double amount,
            String contactEmail,
            String country,
            int updatedAt,
            VarianceAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.weight = weight;
        this.amount = amount;
        this.contactEmail = contactEmail;
        this.country = country;
        this.updatedAt = updatedAt;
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

    public double getDiscount() {
        return discount;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getAmount() {
        return amount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public VarianceAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == VarianceAdjustmentStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == VarianceAdjustmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VarianceAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "variance adjustment", code);
    }

    public double projectedValue() {
        return Math.round((double) updatedAt * discount * 100.0) / 100.0;
    }

    public VarianceAdjustment copy() {
        return new VarianceAdjustment(code, title, discount, weight, amount, contactEmail, country, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
