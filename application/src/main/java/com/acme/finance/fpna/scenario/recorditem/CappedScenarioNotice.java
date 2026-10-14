package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;

/** One capped scenario notice, with what the planners need to act on it. */
public final class CappedScenarioNotice {
    private final String code;
    private final String name;
    private final String ownerId;
    private final String category;
    private final int limit;
    private CappedScenarioNoticeStatus status;

    public CappedScenarioNotice(
            String code,
            String name,
            String ownerId,
            String category,
            int limit,
            CappedScenarioNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.category = category;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCategory() {
        return category;
    }

    public int getLimit() {
        return limit;
    }

    public CappedScenarioNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScenarioNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedScenarioNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CappedScenarioNoticeStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedScenarioNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped scenario notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped scenario notice", code);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public CappedScenarioNotice copy() {
        return new CappedScenarioNotice(code, name, ownerId, category, limit, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
