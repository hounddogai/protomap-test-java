package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;

/** A plan version request as the plan version team keeps it. */
public final class PlanVersionRequest {
    private String code;
    private final String title;
    private String phone;
    private final double taxRate;
    private int expiresAt;
    private double score;
    private final double amount;
    private final int windowDays;
    private final double threshold;
    private final int limit;
    private PlanVersionRequestStatus status;

    public PlanVersionRequest(
            String code,
            String title,
            String phone,
            double taxRate,
            int expiresAt,
            double score,
            double amount,
            int windowDays,
            double threshold,
            int limit,
            PlanVersionRequestStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.taxRate = taxRate;
        this.expiresAt = expiresAt;
        this.score = score;
        this.amount = amount;
        this.windowDays = windowDays;
        this.threshold = threshold;
        this.limit = limit;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getAmount() {
        return amount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getLimit() {
        return limit;
    }

    public PlanVersionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionRequestStatus status) {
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

    public boolean canMoveTo(PlanVersionRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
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
                return next == PlanVersionRequestStatus.COMPLETED || next == PlanVersionRequestStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "plan version request", code);
    }

    public double effectiveLoad() {
        return Math.round(amount * (double) windowDays * 100.0) / 100.0;
    }

    public PlanVersionRequest copy() {
        return new PlanVersionRequest(
                code,
                title,
                phone,
                taxRate,
                expiresAt,
                score,
                amount,
                windowDays,
                threshold,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
