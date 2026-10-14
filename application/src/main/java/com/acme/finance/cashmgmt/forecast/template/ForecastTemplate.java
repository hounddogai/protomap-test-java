package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;

/** The record of a forecast template and its current status. */
public final class ForecastTemplate {
    private String code;
    private String name;
    private final boolean archived;
    private int sequence;
    private final double principal;
    private String externalRef;
    private final double minimum;
    private final String entityCode;
    private ForecastTemplateStatus status;

    public ForecastTemplate(
            String code,
            String name,
            boolean archived,
            int sequence,
            double principal,
            String externalRef,
            double minimum,
            String entityCode,
            ForecastTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.sequence = sequence;
        this.principal = principal;
        this.externalRef = externalRef;
        this.minimum = minimum;
        this.entityCode = entityCode;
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

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ForecastTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastTemplateStatus status) {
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

    public boolean canMoveTo(ForecastTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ForecastTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) sequence - principal) * 100.0) / 100.0;
    }

    public ForecastTemplate copy() {
        return new ForecastTemplate(
                code,
                name,
                archived,
                sequence,
                principal,
                externalRef,
                minimum,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
