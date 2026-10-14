package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.text.Text;

/** A fallback scenario template. Its code is unique within a tenant. */
public final class FallbackScenarioTemplate {
    private final String code;
    private String title;
    private final String description;
    private final int valueDate;
    private final double ceiling;
    private final double ratio;
    private final double rate;
    private final int quantity;
    private final String phone;
    private final String entityCode;
    private final String region;
    private FallbackScenarioTemplateStatus status;

    public FallbackScenarioTemplate(
            String code,
            String title,
            String description,
            int valueDate,
            double ceiling,
            double ratio,
            double rate,
            int quantity,
            String phone,
            String entityCode,
            String region,
            FallbackScenarioTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.valueDate = valueDate;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.rate = rate;
        this.quantity = quantity;
        this.phone = phone;
        this.entityCode = entityCode;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public double getRate() {
        return rate;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getPhone() {
        return phone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getRegion() {
        return region;
    }

    public FallbackScenarioTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackScenarioTemplateStatus status) {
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

    public boolean canMoveTo(FallbackScenarioTemplateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FallbackScenarioTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback scenario template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) quantity * rate * 100.0) / 100.0;
    }

    public FallbackScenarioTemplate copy() {
        return new FallbackScenarioTemplate(
                code,
                title,
                description,
                valueDate,
                ceiling,
                ratio,
                rate,
                quantity,
                phone,
                entityCode,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
