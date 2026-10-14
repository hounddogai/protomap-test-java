package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A filing digest. Its code is unique within a tenant. */
public final class FilingDigest {
    private String code;
    private final String label;
    private final double score;
    private String channel;
    private final List<String> tags;
    private final double budget;
    private final int valueDate;
    private final double principal;
    private final boolean approved;
    private final int tenorDays;
    private final double margin;
    private FilingDigestStatus status;

    public FilingDigest(
            String code,
            String label,
            double score,
            String channel,
            List<String> tags,
            double budget,
            int valueDate,
            double principal,
            boolean approved,
            int tenorDays,
            double margin,
            FilingDigestStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.channel = channel;
        this.tags = tags;
        this.budget = budget;
        this.valueDate = valueDate;
        this.principal = principal;
        this.approved = approved;
        this.tenorDays = tenorDays;
        this.margin = margin;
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

    public double getScore() {
        return score;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMargin() {
        return margin;
    }

    public FilingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(FilingDigestStatus status) {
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

    public boolean canMoveTo(FilingDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(FilingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing digest", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round(budget * margin * 100.0) / 100.0;
    }

    public FilingDigest copy() {
        return new FilingDigest(
                code,
                label,
                score,
                channel,
                tags,
                budget,
                valueDate,
                principal,
                approved,
                tenorDays,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
