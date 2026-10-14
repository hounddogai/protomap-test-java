package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.text.Text;

/** One tax lot request, with what the planners need to act on it. */
public final class TaxLotRequest {
    private final String code;
    private final String name;
    private int expiresAt;
    private double score;
    private final double threshold;
    private double weight;
    private final int limit;
    private final boolean approved;
    private final double discount;
    private TaxLotRequestStatus status;

    public TaxLotRequest(
            String code,
            String name,
            int expiresAt,
            double score,
            double threshold,
            double weight,
            int limit,
            boolean approved,
            double discount,
            TaxLotRequestStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.score = score;
        this.threshold = threshold;
        this.weight = weight;
        this.limit = limit;
        this.approved = approved;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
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

    public double getThreshold() {
        return threshold;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getDiscount() {
        return discount;
    }

    public TaxLotRequestStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotRequestStatus status) {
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

    public boolean canMoveTo(TaxLotRequestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TaxLotRequestStatus.REVOKED || next == TaxLotRequestStatus.EXPIRED;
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
                return next == TaxLotRequestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot request", code);
    }

    public double adjustedLoad() {
        return Math.round(score * discount * 100.0) / 100.0;
    }

    public TaxLotRequest copy() {
        return new TaxLotRequest(code, name, expiresAt, score, threshold, weight, limit, approved, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
