package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a strict renewal policy and its current status. */
public final class StrictRenewalPolicy {
    private String code;
    private String title;
    private final List<String> tags;
    private final double interestRate;
    private int version;
    private String currency;
    private int limit;
    private final String category;
    private StrictRenewalPolicyStatus status;

    public StrictRenewalPolicy(
            String code,
            String title,
            List<String> tags,
            double interestRate,
            int version,
            String currency,
            int limit,
            String category,
            StrictRenewalPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.interestRate = interestRate;
        this.version = version;
        this.currency = currency;
        this.limit = limit;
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

    public List<String> getTags() {
        return tags;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getCategory() {
        return category;
    }

    public StrictRenewalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(StrictRenewalPolicyStatus status) {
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

    public boolean canMoveTo(StrictRenewalPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StrictRenewalPolicyStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == StrictRenewalPolicyStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == StrictRenewalPolicyStatus.SUSPENDED || next == StrictRenewalPolicyStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == StrictRenewalPolicyStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictRenewalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict renewal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round((double) version * interestRate * 100.0) / 100.0;
    }

    public StrictRenewalPolicy copy() {
        return new StrictRenewalPolicy(code, title, tags, interestRate, version, currency, limit, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
