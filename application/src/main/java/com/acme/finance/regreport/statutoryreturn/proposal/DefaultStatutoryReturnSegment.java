package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A default statutory return segment. Its code is unique within a tenant. */
public final class DefaultStatutoryReturnSegment {
    private final String code;
    private final String title;
    private final String counterparty;
    private final String externalRef;
    private final String source;
    private final double discount;
    private final boolean active;
    private final List<String> tags;
    private final boolean pinned;
    private final double cost;
    private DefaultStatutoryReturnSegmentStatus status;

    public DefaultStatutoryReturnSegment(
            String code,
            String title,
            String counterparty,
            String externalRef,
            String source,
            double discount,
            boolean active,
            List<String> tags,
            boolean pinned,
            double cost,
            DefaultStatutoryReturnSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.externalRef = externalRef;
        this.source = source;
        this.discount = discount;
        this.active = active;
        this.tags = tags;
        this.pinned = pinned;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSource() {
        return source;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isActive() {
        return active;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getCost() {
        return cost;
    }

    public DefaultStatutoryReturnSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultStatutoryReturnSegmentStatus status) {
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

    public boolean canMoveTo(DefaultStatutoryReturnSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultStatutoryReturnSegmentStatus.APPROVED || next == DefaultStatutoryReturnSegmentStatus.WITHDRAWN;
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

    public void moveTo(DefaultStatutoryReturnSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default statutory return segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double weightedExposure() {
        return Math.round((cost - discount) * 100.0) / 100.0;
    }

    public DefaultStatutoryReturnSegment copy() {
        return new DefaultStatutoryReturnSegment(
                code,
                title,
                counterparty,
                externalRef,
                source,
                discount,
                active,
                tags,
                pinned,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
