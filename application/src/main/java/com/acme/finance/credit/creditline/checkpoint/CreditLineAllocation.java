package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A credit line allocation as the credit line team keeps it. */
public final class CreditLineAllocation {
    private final String code;
    private final String name;
    private int expiresAt;
    private final int windowDays;
    private final boolean pinned;
    private final String locale;
    private final double principal;
    private final String channel;
    private final List<String> tags;
    private final String ownerId;
    private final String counterparty;
    private CreditLineAllocationStatus status;

    public CreditLineAllocation(
            String code,
            String name,
            int expiresAt,
            int windowDays,
            boolean pinned,
            String locale,
            double principal,
            String channel,
            List<String> tags,
            String ownerId,
            String counterparty,
            CreditLineAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.windowDays = windowDays;
        this.pinned = pinned;
        this.locale = locale;
        this.principal = principal;
        this.channel = channel;
        this.tags = tags;
        this.ownerId = ownerId;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLocale() {
        return locale;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChannel() {
        return channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CreditLineAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineAllocationStatus status) {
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

    public boolean canMoveTo(CreditLineAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round(((double) windowDays + principal) * 100.0) / 100.0;
    }

    public CreditLineAllocation copy() {
        return new CreditLineAllocation(
                code,
                name,
                expiresAt,
                windowDays,
                pinned,
                locale,
                principal,
                channel,
                tags,
                ownerId,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
