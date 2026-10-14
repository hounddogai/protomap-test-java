package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;

/** A plan version reservation as the plan version team keeps it. */
public final class PlanVersionReservation {
    private String code;
    private final String title;
    private final double budget;
    private final String category;
    private String region;
    private final String ledgerCode;
    private final String phone;
    private final String channel;
    private double cost;
    private final int valueDate;
    private int expiresAt;
    private PlanVersionReservationStatus status;

    public PlanVersionReservation(
            String code,
            String title,
            double budget,
            String category,
            String region,
            String ledgerCode,
            String phone,
            String channel,
            double cost,
            int valueDate,
            int expiresAt,
            PlanVersionReservationStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.category = category;
        this.region = region;
        this.ledgerCode = ledgerCode;
        this.phone = phone;
        this.channel = channel;
        this.cost = cost;
        this.valueDate = valueDate;
        this.expiresAt = expiresAt;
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

    public double getBudget() {
        return budget;
    }

    public String getCategory() {
        return category;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getPhone() {
        return phone;
    }

    public String getChannel() {
        return channel;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public PlanVersionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "plan version reservation", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) expiresAt + (double) valueDate) * 100.0) / 100.0;
    }

    public PlanVersionReservation copy() {
        return new PlanVersionReservation(
                code,
                title,
                budget,
                category,
                region,
                ledgerCode,
                phone,
                channel,
                cost,
                valueDate,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
