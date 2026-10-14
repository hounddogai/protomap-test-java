package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a rating summary and its current status. */
public final class RatingSummary {
    private String code;
    private final String label;
    private final String glAccount;
    private String name;
    private double maximum;
    private final String fiscalPeriod;
    private final List<String> tags;
    private final String segment;
    private final String costCenter;
    private RatingSummaryStatus status;

    public RatingSummary(
            String code,
            String label,
            String glAccount,
            String name,
            double maximum,
            String fiscalPeriod,
            List<String> tags,
            String segment,
            String costCenter,
            RatingSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.name = name;
        this.maximum = maximum;
        this.fiscalPeriod = fiscalPeriod;
        this.tags = tags;
        this.segment = segment;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSegment() {
        return segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public RatingSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RatingSummaryStatus status) {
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

    public boolean canMoveTo(RatingSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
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

    public void moveTo(RatingSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rating summary", code);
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
        return maximum;
    }

    public RatingSummary copy() {
        return new RatingSummary(
                code,
                label,
                glAccount,
                name,
                maximum,
                fiscalPeriod,
                tags,
                segment,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
