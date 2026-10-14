package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a fallback remeasurement template and its current status. */
public final class FallbackRemeasurementTemplate {
    private final String code;
    private String label;
    private final List<String> tags;
    private final String fiscalPeriod;
    private String description;
    private final double amount;
    private FallbackRemeasurementTemplateStatus status;

    public FallbackRemeasurementTemplate(
            String code,
            String label,
            List<String> tags,
            String fiscalPeriod,
            String description,
            double amount,
            FallbackRemeasurementTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.description = description;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public FallbackRemeasurementTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRemeasurementTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackRemeasurementTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FallbackRemeasurementTemplateStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackRemeasurementTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback remeasurement template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback remeasurement template", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return amount;
    }

    public FallbackRemeasurementTemplate copy() {
        return new FallbackRemeasurementTemplate(code, label, tags, fiscalPeriod, description, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
