package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A strict driver tier. Its code is unique within a tenant. */
public final class StrictDriverTier {
    private final String code;
    private String name;
    private final boolean visible;
    private final List<String> tags;
    private String locale;
    private String channel;
    private final double ceiling;
    private final double cost;
    private final String reviewer;
    private final double approvalLimit;
    private StrictDriverTierStatus status;

    public StrictDriverTier(
            String code,
            String name,
            boolean visible,
            List<String> tags,
            String locale,
            String channel,
            double ceiling,
            double cost,
            String reviewer,
            double approvalLimit,
            StrictDriverTierStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.tags = tags;
        this.locale = locale;
        this.channel = channel;
        this.ceiling = ceiling;
        this.cost = cost;
        this.reviewer = reviewer;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getCost() {
        return cost;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public StrictDriverTierStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDriverTierStatus status) {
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

    public boolean canMoveTo(StrictDriverTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StrictDriverTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict driver tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round((cost - approvalLimit) * 100.0) / 100.0;
    }

    public StrictDriverTier copy() {
        return new StrictDriverTier(
                code,
                name,
                visible,
                tags,
                locale,
                channel,
                ceiling,
                cost,
                reviewer,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
