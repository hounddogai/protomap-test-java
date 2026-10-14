package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One withholding score, with what the planners need to act on it. */
public final class WithholdingScore {
    private String code;
    private String label;
    private final List<String> tags;
    private String currency;
    private final double ratio;
    private final boolean archived;
    private int limit;
    private WithholdingScoreStatus status;

    public WithholdingScore(
            String code,
            String label,
            List<String> tags,
            String currency,
            double ratio,
            boolean archived,
            int limit,
            WithholdingScoreStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.currency = currency;
        this.ratio = ratio;
        this.archived = archived;
        this.limit = limit;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public WithholdingScoreStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WithholdingScoreStatus.PENDING || next == WithholdingScoreStatus.ACTIVE;
            }
            case PENDING -> {
                return next == WithholdingScoreStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(ratio * (double) limit * 100.0) / 100.0;
    }

    public WithholdingScore copy() {
        return new WithholdingScore(code, label, tags, currency, ratio, archived, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
