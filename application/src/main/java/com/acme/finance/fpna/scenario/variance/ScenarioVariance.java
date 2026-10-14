package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;

/** The record of a scenario variance and its current status. */
public final class ScenarioVariance {
    private final String code;
    private final String title;
    private final int quantity;
    private final String category;
    private final String notes;
    private final String unit;
    private final double taxRate;
    private final String glAccount;
    private int endsAt;
    private final int windowDays;
    private final double exposure;
    private ScenarioVarianceStatus status;

    public ScenarioVariance(
            String code,
            String title,
            int quantity,
            String category,
            String notes,
            String unit,
            double taxRate,
            String glAccount,
            int endsAt,
            int windowDays,
            double exposure,
            ScenarioVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.category = category;
        this.notes = notes;
        this.unit = unit;
        this.taxRate = taxRate;
        this.glAccount = glAccount;
        this.endsAt = endsAt;
        this.windowDays = windowDays;
        this.exposure = exposure;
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

    public String getCategory() {
        return category;
    }

    public String getNotes() {
        return notes;
    }

    public String getUnit() {
        return unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getExposure() {
        return exposure;
    }

    public ScenarioVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioVarianceStatus status) {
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

    public boolean canMoveTo(ScenarioVarianceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ScenarioVarianceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scenario variance", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) endsAt - taxRate) * 100.0) / 100.0;
    }

    public ScenarioVariance copy() {
        return new ScenarioVariance(
                code,
                title,
                quantity,
                category,
                notes,
                unit,
                taxRate,
                glAccount,
                endsAt,
                windowDays,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
