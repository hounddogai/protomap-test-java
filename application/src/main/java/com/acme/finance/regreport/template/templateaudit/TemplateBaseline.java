package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A template baseline. Its code is unique within a tenant. */
public final class TemplateBaseline {
    private final String code;
    private final String label;
    private final double interestRate;
    private final String region;
    private int createdAt;
    private final double exposure;
    private final List<String> tags;
    private TemplateBaselineStatus status;

    public TemplateBaseline(
            String code,
            String label,
            double interestRate,
            String region,
            int createdAt,
            double exposure,
            List<String> tags,
            TemplateBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.region = region;
        this.createdAt = createdAt;
        this.exposure = exposure;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getRegion() {
        return region;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getExposure() {
        return exposure;
    }

    public List<String> getTags() {
        return tags;
    }

    public TemplateBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateBaselineStatus status) {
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

    public boolean canMoveTo(TemplateBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TemplateBaselineStatus.VALIDATED || next == TemplateBaselineStatus.RETIRED;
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

    public void moveTo(TemplateBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(exposure * (double) createdAt * 100.0) / 100.0;
    }

    public TemplateBaseline copy() {
        return new TemplateBaseline(code, label, interestRate, region, createdAt, exposure, tags, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
