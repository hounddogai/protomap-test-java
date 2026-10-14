package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One deferral group, with what the planners need to act on it. */
public final class DeferralGroup {
    private String code;
    private String name;
    private final boolean archived;
    private final String counterparty;
    private String entityCode;
    private final List<String> tags;
    private int graceDays;
    private DeferralGroupStatus status;

    public DeferralGroup(
            String code,
            String name,
            boolean archived,
            String counterparty,
            String entityCode,
            List<String> tags,
            int graceDays,
            DeferralGroupStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.counterparty = counterparty;
        this.entityCode = entityCode;
        this.tags = tags;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public DeferralGroupStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DeferralGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == DeferralGroupStatus.DRAINING || next == DeferralGroupStatus.STOPPED;
            }
            case READY -> {
                return next == DeferralGroupStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "deferral group", code);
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
        return (double) graceDays;
    }

    public DeferralGroup copy() {
        return new DeferralGroup(code, name, archived, counterparty, entityCode, tags, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
