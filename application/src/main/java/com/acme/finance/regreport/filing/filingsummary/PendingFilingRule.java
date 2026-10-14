package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a pending filing rule and its current status. */
public final class PendingFilingRule {
    private String code;
    private String title;
    private final List<String> tags;
    private int version;
    private double principal;
    private final String country;
    private PendingFilingRuleStatus status;

    public PendingFilingRule(
            String code,
            String title,
            List<String> tags,
            int version,
            double principal,
            String country,
            PendingFilingRuleStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.version = version;
        this.principal = principal;
        this.country = country;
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

    public List<String> getTags() {
        return tags;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getCountry() {
        return country;
    }

    public PendingFilingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingFilingRuleStatus status) {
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

    public boolean canMoveTo(PendingFilingRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PendingFilingRuleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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
                return next == PendingFilingRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingFilingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending filing rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "pending filing rule", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round(((double) version - principal) * 100.0) / 100.0;
    }

    public PendingFilingRule copy() {
        return new PendingFilingRule(code, title, tags, version, principal, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
