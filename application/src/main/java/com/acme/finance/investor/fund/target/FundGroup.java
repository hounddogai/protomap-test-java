package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One fund group, with what the planners need to act on it. */
public final class FundGroup {
    private String code;
    private String title;
    private final String reviewer;
    private double score;
    private final int limit;
    private final String phone;
    private final Map<String, String> attributes;
    private int version;
    private final int quantity;
    private final double ceiling;
    private FundGroupStatus status;

    public FundGroup(
            String code,
            String title,
            String reviewer,
            double score,
            int limit,
            String phone,
            Map<String, String> attributes,
            int version,
            int quantity,
            double ceiling,
            FundGroupStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.score = score;
        this.limit = limit;
        this.phone = phone;
        this.attributes = attributes;
        this.version = version;
        this.quantity = quantity;
        this.ceiling = ceiling;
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

    public String getReviewer() {
        return reviewer;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getLimit() {
        return limit;
    }

    public String getPhone() {
        return phone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public FundGroupStatus getStatus() {
        return status;
    }

    public void setStatus(FundGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundGroupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FundGroupStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double projectedTotal() {
        return Math.round(((double) quantity + (double) version) * 100.0) / 100.0;
    }

    public FundGroup copy() {
        return new FundGroup(
                code,
                title,
                reviewer,
                score,
                limit,
                phone,
                attributes,
                version,
                quantity,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
