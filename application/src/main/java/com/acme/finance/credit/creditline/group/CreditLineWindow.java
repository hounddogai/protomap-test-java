package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One credit line window, with what the planners need to act on it. */
public final class CreditLineWindow {
    private final String code;
    private final String name;
    private final String checksum;
    private final String glAccount;
    private final List<String> tags;
    private final double score;
    private final double discount;
    private CreditLineWindowStatus status;

    public CreditLineWindow(
            String code,
            String name,
            String checksum,
            String glAccount,
            List<String> tags,
            double score,
            double discount,
            CreditLineWindowStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.glAccount = glAccount;
        this.tags = tags;
        this.score = score;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public CreditLineWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineWindowStatus status) {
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

    public boolean canMoveTo(CreditLineWindowStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CreditLineWindowStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == CreditLineWindowStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedTotal() {
        return Math.round(score * discount * 100.0) / 100.0;
    }

    public CreditLineWindow copy() {
        return new CreditLineWindow(code, name, checksum, glAccount, tags, score, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
