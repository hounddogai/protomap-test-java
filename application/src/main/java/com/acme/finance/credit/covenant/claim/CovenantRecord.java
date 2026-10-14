package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One covenant record, with what the planners need to act on it. */
public final class CovenantRecord {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String channel;
    private final String reviewer;
    private final List<String> tags;
    private final double amount;
    private CovenantRecordStatus status;

    public CovenantRecord(
            String code,
            String title,
            String costCenter,
            String channel,
            String reviewer,
            List<String> tags,
            double amount,
            CovenantRecordStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.channel = channel;
        this.reviewer = reviewer;
        this.tags = tags;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getChannel() {
        return channel;
    }

    public String getReviewer() {
        return reviewer;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getAmount() {
        return amount;
    }

    public CovenantRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantRecordStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CovenantRecordStatus.VALIDATED || next == CovenantRecordStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == CovenantRecordStatus.PUBLISHED || next == CovenantRecordStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CovenantRecordStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "covenant record", code);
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
        return amount;
    }

    public CovenantRecord copy() {
        return new CovenantRecord(code, title, costCenter, channel, reviewer, tags, amount, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
