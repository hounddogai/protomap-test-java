package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;

/** One adaptive amortization adjustment, with what the planners need to act on it. */
public final class AdaptiveAmortizationAdjustment {
    private String code;
    private String title;
    private final boolean pinned;
    private String phone;
    private int updatedAt;
    private int version;
    private final String category;
    private double weight;
    private final int graceDays;
    private final int endsAt;
    private AdaptiveAmortizationAdjustmentStatus status;

    public AdaptiveAmortizationAdjustment(
            String code,
            String title,
            boolean pinned,
            String phone,
            int updatedAt,
            int version,
            String category,
            double weight,
            int graceDays,
            int endsAt,
            AdaptiveAmortizationAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.phone = phone;
        this.updatedAt = updatedAt;
        this.version = version;
        this.category = category;
        this.weight = weight;
        this.graceDays = graceDays;
        this.endsAt = endsAt;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public AdaptiveAmortizationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAmortizationAdjustmentStatus status) {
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

    public boolean canMoveTo(AdaptiveAmortizationAdjustmentStatus next) {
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
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AdaptiveAmortizationAdjustmentStatus.DONE || next == AdaptiveAmortizationAdjustmentStatus.FAILED;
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

    public void moveTo(AdaptiveAmortizationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive amortization adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) version + (double) updatedAt) * 100.0) / 100.0;
    }

    public AdaptiveAmortizationAdjustment copy() {
        return new AdaptiveAmortizationAdjustment(
                code,
                title,
                pinned,
                phone,
                updatedAt,
                version,
                category,
                weight,
                graceDays,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
