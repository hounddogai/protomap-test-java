package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One seasonal period close batch, with what the planners need to act on it. */
public final class SeasonalPeriodCloseBatch {
    private String code;
    private String title;
    private String segment;
    private final double principal;
    private final double ceiling;
    private String description;
    private final List<String> tags;
    private double ratio;
    private SeasonalPeriodCloseBatchStatus status;

    public SeasonalPeriodCloseBatch(
            String code,
            String title,
            String segment,
            double principal,
            double ceiling,
            String description,
            List<String> tags,
            double ratio,
            SeasonalPeriodCloseBatchStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.principal = principal;
        this.ceiling = ceiling;
        this.description = description;
        this.tags = tags;
        this.ratio = ratio;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public SeasonalPeriodCloseBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPeriodCloseBatchStatus status) {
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

    public boolean canMoveTo(SeasonalPeriodCloseBatchStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == SeasonalPeriodCloseBatchStatus.PUBLISHED || next == SeasonalPeriodCloseBatchStatus.RETIRED;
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

    public void moveTo(SeasonalPeriodCloseBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal period close batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round((ceiling - ratio) * 100.0) / 100.0;
    }

    public SeasonalPeriodCloseBatch copy() {
        return new SeasonalPeriodCloseBatch(code, title, segment, principal, ceiling, description, tags, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
