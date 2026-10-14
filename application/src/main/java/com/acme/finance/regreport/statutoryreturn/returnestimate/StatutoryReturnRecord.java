package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;

/** The record of a statutory return record and its current status. */
public final class StatutoryReturnRecord {
    private String code;
    private String name;
    private String source;
    private final String segment;
    private final String channel;
    private final boolean pinned;
    private final String summary;
    private final int valueDate;
    private final String phone;
    private StatutoryReturnRecordStatus status;

    public StatutoryReturnRecord(
            String code,
            String name,
            String source,
            String segment,
            String channel,
            boolean pinned,
            String summary,
            int valueDate,
            String phone,
            StatutoryReturnRecordStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.segment = segment;
        this.channel = channel;
        this.pinned = pinned;
        this.summary = summary;
        this.valueDate = valueDate;
        this.phone = phone;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSegment() {
        return segment;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getPhone() {
        return phone;
    }

    public StatutoryReturnRecordStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == StatutoryReturnRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "statutory return record", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public StatutoryReturnRecord copy() {
        return new StatutoryReturnRecord(
                code,
                name,
                source,
                segment,
                channel,
                pinned,
                summary,
                valueDate,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
