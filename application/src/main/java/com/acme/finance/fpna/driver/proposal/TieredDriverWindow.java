package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a tiered driver window and its current status. */
public final class TieredDriverWindow {
    private String code;
    private final String name;
    private String country;
    private final int windowDays;
    private double budget;
    private final double maximum;
    private int endsAt;
    private final double approvalLimit;
    private String category;
    private final String unit;
    private int revision;
    private TieredDriverWindowStatus status;

    public TieredDriverWindow(
            String code,
            String name,
            String country,
            int windowDays,
            double budget,
            double maximum,
            int endsAt,
            double approvalLimit,
            String category,
            String unit,
            int revision,
            TieredDriverWindowStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.windowDays = windowDays;
        this.budget = budget;
        this.maximum = maximum;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.category = category;
        this.unit = unit;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUnit() {
        return unit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public TieredDriverWindowStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDriverWindowStatus status) {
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

    public boolean canMoveTo(TieredDriverWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredDriverWindowStatus.FAILED;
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
                return next == TieredDriverWindowStatus.FAILED;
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

    public void moveTo(TieredDriverWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered driver window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tiered driver window", code);
    }

    public double adjustedExposure() {
        return Math.round((maximum + budget) * 100.0) / 100.0;
    }

    public TieredDriverWindow copy() {
        return new TieredDriverWindow(
                code,
                name,
                country,
                windowDays,
                budget,
                maximum,
                endsAt,
                approvalLimit,
                category,
                unit,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
