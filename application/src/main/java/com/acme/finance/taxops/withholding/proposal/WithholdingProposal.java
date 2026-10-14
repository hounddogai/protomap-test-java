package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A withholding proposal. Its code is unique within a tenant. */
public final class WithholdingProposal {
    private String code;
    private String title;
    private double exposure;
    private final double maximum;
    private final String unit;
    private final Map<String, String> attributes;
    private final String country;
    private final List<String> tags;
    private final String fiscalPeriod;
    private final String category;
    private WithholdingProposalStatus status;

    public WithholdingProposal(
            String code,
            String title,
            double exposure,
            double maximum,
            String unit,
            Map<String, String> attributes,
            String country,
            List<String> tags,
            String fiscalPeriod,
            String category,
            WithholdingProposalStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.maximum = maximum;
        this.unit = unit;
        this.attributes = attributes;
        this.country = country;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.category = category;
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

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getUnit() {
        return unit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCategory() {
        return category;
    }

    public WithholdingProposalStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingProposalStatus status) {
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

    public boolean canMoveTo(WithholdingProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == WithholdingProposalStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == WithholdingProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netValue() {
        return Math.round((maximum + exposure) * 100.0) / 100.0;
    }

    public WithholdingProposal copy() {
        return new WithholdingProposal(
                code,
                title,
                exposure,
                maximum,
                unit,
                attributes,
                country,
                tags,
                fiscalPeriod,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
